package io.github.aedev.flow.ui.components.donation

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class DonationScheduleTest {
    private val now = 10_000_000_000L
    @Test fun firstLaunch() {
        assertThat(DonationSchedule.decide(now, 0, 0, false)).isEqualTo(DonationDecision.SHOW)
    }
    @Test fun interval() {
        assertThat(DonationSchedule.decide(now, 1, now - DonationSchedule.INTERVAL_MS + 1, false)).isEqualTo(DonationDecision.WAIT)
        assertThat(DonationSchedule.decide(now, 1, now - DonationSchedule.INTERVAL_MS, false)).isEqualTo(DonationDecision.SHOW)
    }
    @Test fun disabled() {
        assertThat(DonationSchedule.decide(now, 0, 0, true)).isEqualTo(DonationDecision.WAIT)
    }
}
