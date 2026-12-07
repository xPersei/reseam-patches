package app.xpersei.patches.instagram

import app.reseam.patch.CompatiblePackage
import app.reseam.patch.MethodTarget
import app.reseam.patch.Type
import app.reseam.patch.after
import app.reseam.patch.invoke
import app.reseam.patch.klass
import app.reseam.patch.method
import app.reseam.patch.patch
import app.reseam.patch.point

private val INSTAGRAM: CompatiblePackage = "com.instagram.android"("453.0.0.57.79")

/**
 * Hides the comment buttons by flipping the flags Instagram itself uses to leave them out:
 * Reels take the "getCommentButtonAndCount: HIDDEN" path when ClipsViewerConfig.hideCommentButton
 * is set, and the Home feed UFI drops the button when isCommentsEnabled is false.
 */
val hideCommentButtons = patch(XperseiInstagramStrings.hideCommentButtons) {
    description(XperseiInstagramStrings.hideCommentButtonsDescription)
    compatibleWith(INSTAGRAM)

    execute {
        clipsViewerConfig.method("<init>").after {
            thisObject.set(reelsHideCommentButton, bool(true))
        }
        feedUfiConfig.method("<init>").after {
            thisObject.set(feedCommentsEnabled, bool(false))
        }
    }
}

private val clipsViewerConfig = klass("com.instagram.clips.intf.ClipsViewerConfig")

private val reelsHideCommentButton = labelledBoolean(clipsViewerConfig.method("toString"), ", hideCommentButton=")

private val feedUfiConfig = klass("feedUfiConfig") { strings(", isRepostButtonEnabled=", ", isCommentsEnabled=") }

private val feedCommentsEnabled = labelledBoolean(feedUfiConfig.method("toString"), ", isCommentsEnabled=")

// Same lookup the official bundle uses for feedUfiConfig: the field whose value toString appends after its label.
private fun labelledBoolean(toString: MethodTarget, label: String) =
    toString.point { string(label); then(within = 6) { invokeVirtual { name("append"); params(Type.Boolean) } } }
        .writer(1)
        .field(label.trim(',', ' ', '='))
