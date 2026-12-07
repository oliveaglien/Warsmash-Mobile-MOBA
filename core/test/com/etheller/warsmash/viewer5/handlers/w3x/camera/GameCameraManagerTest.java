package com.etheller.warsmash.viewer5.handlers.w3x.camera;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class GameCameraManagerTest {
	@Test
	public void renderFollowSmoothingEasesAcrossFramesAndIsFrameRateIndependent() {
		final float oneStep = GameCameraManager.smoothFollowValue(0, 100, 0.04f, 0.08f);
		final float twoSteps = GameCameraManager.smoothFollowValue(oneStep, 100, 0.04f, 0.08f);
		final float oneLongStep = GameCameraManager.smoothFollowValue(0, 100, 0.08f, 0.08f);

		assertEquals(oneLongStep, twoSteps, 0.0001f);
		assertEquals(63.212f, oneLongStep, 0.01f);
	}

	@Test
	public void renderFollowSmoothingHandlesZeroTimeAndDisabledSmoothing() {
		assertEquals(12, GameCameraManager.smoothFollowValue(12, 100, 0, 0.08f));
		assertEquals(100, GameCameraManager.smoothFollowValue(12, 100, 0.08f, 0));
	}
}
