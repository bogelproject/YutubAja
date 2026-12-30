package io.github.aedev.flow.ui.components.donation

import java.util.concurrent.TimeUnit

/** What the donation prompt should do on this launch. */
enum class DonationDecision {
    /** First time the schedule runs: remember today and wait out the grace period. */
    START_GRACE,
    WAIT,
    SHOW,
}

/** Show on first eligible launch, then at most once every 72 hours; respect permanent opt-out. */
object DonationSchedule {
    val GRACE_MS: Long = 0L
    val INTERVAL_MS: Long = TimeUnit.DAYS.toMillis(3)

    fun decide(
        nowMs: Long,
        firstLaunchMs: Long,
        lastShownMs: Long,
        disabled: Boolean,
    ): DonationDecision =
        when {
            disabled -> DonationDecision.WAIT
            firstLaunchMs == 0L -> DonationDecision.SHOW
            lastShownMs != 0L && nowMs - lastShownMs < INTERVAL_MS -> DonationDecision.WAIT
            else -> DonationDecision.SHOW
        }
}
