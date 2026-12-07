package com.etheller.warsmash.viewer5.handlers.w3x.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MeleeUIMobileTouchTest {
	@Test
	public void rightHalfCameraModeAcceptsAnyHeightButNotTheBoundary() {
		assertFalse(MeleeUIMobile.cameraSwipeStartsAt(500, 900, 1000, 1000, true));
		assertFalse(MeleeUIMobile.cameraSwipeStartsAt(499, 100, 1000, 1000, true));
		assertTrue(MeleeUIMobile.cameraSwipeStartsAt(501, 100, 1000, 1000, true));
		assertTrue(MeleeUIMobile.cameraSwipeStartsAt(501, 900, 1000, 1000, true));
	}

	@Test
	public void defaultCameraSwipeAreaRemainsUpperRight() {
		assertTrue(MeleeUIMobile.cameraSwipeStartsAt(501, 451, 1000, 1000, false));
		assertFalse(MeleeUIMobile.cameraSwipeStartsAt(501, 450, 1000, 1000, false));
		assertFalse(MeleeUIMobile.cameraSwipeStartsAt(500, 900, 1000, 1000, false));
	}

	@Test
	public void mobileChatButtonIsAvailableBeforeHeroSelectionAndWithTheClassicConsole() {
		assertTrue(MeleeUIMobile.mobileChatButtonAllowed(true, true));
		assertFalse(MeleeUIMobile.mobileChatButtonAllowed(false, true));
		assertFalse(MeleeUIMobile.mobileChatButtonAllowed(true, false));
	}

	@Test
	public void classicHudToggleTemporarilyShowsTheConsole() {
		assertTrue(MeleeUIMobile.shouldHideConsole(true, true, false));
		assertFalse(MeleeUIMobile.shouldHideConsole(true, true, true));
		assertFalse(MeleeUIMobile.shouldHideConsole(true, false, false));
		assertFalse(MeleeUIMobile.shouldHideConsole(false, true, false));
	}

	@Test
	public void classicHudToggleIsAvailableWhileEitherHudModeIsInUse() {
		assertTrue(MeleeUIMobile.shouldShowHudToggle(true, true, true, true, false));
		assertTrue(MeleeUIMobile.shouldShowHudToggle(true, true, true, false, true));
		assertFalse(MeleeUIMobile.shouldShowHudToggle(false, true, true, true, false));
		assertFalse(MeleeUIMobile.shouldShowHudToggle(true, false, true, true, false));
		assertFalse(MeleeUIMobile.shouldShowHudToggle(true, true, false, true, false));
		assertFalse(MeleeUIMobile.shouldShowHudToggle(true, true, true, false, false));
	}

	@Test
	public void classicHudJoystickNeedsAnEligibleSelectionOrNoSelection() {
		assertTrue(MeleeUIMobile.shouldShowClassicHudJoystick(true, true, true, true, true, true, false));
		assertTrue(MeleeUIMobile.shouldShowClassicHudJoystick(true, true, true, true, false, false, true));
		assertFalse(MeleeUIMobile.shouldShowClassicHudJoystick(true, true, true, true, true, false, false));
		assertFalse(MeleeUIMobile.shouldShowClassicHudJoystick(false, true, true, true, true, true, false));
		assertFalse(MeleeUIMobile.shouldShowClassicHudJoystick(true, true, false, true, true, true, false));
	}

	@Test
	public void classicHudShiftOnlyAppearsForTouchableVisibleConsole() {
		assertTrue(MeleeUIMobile.shouldShowClassicHudShiftButton(true, true, true, true, true));
		assertFalse(MeleeUIMobile.shouldShowClassicHudShiftButton(false, true, true, true, true));
		assertFalse(MeleeUIMobile.shouldShowClassicHudShiftButton(true, true, true, true, false));
		assertFalse(MeleeUIMobile.shouldShowClassicHudShiftButton(true, true, false, true, true));
	}

	@Test
	public void clickableHeroBarUiTakesPriorityOverClassicHudJoystick() {
		assertFalse(MeleeUIMobile.shouldCaptureClassicHudJoystick(true, true));
		assertTrue(MeleeUIMobile.shouldCaptureClassicHudJoystick(true, false));
		assertFalse(MeleeUIMobile.shouldCaptureClassicHudJoystick(false, false));
	}

	@Test
	public void defaultHudToggleSitsBesideTheHealthAndManaBar() {
		final float width = 400;
		final float unit = 360;
		final float toggleCenter = MeleeUIMobile.defaultHudToggleCenterX(width, unit);
		assertTrue(toggleCenter > ((width / 2) + (0.531f * unit / 2)));
		assertTrue(toggleCenter + (0.14f * unit / 2) <= width);
		assertTrue(Math.abs(MeleeUIMobile.defaultHudToggleCenterY(720, unit) - (0.04f * unit)) < (0.006f * unit));
	}

	@Test
	public void floatingJoystickActivationAreaCoversTheLowerLeftThirtyFivePercent() {
		assertTrue(MeleeUIMobile.floatingJoystickStartsAt(350, 750, 1000, 1000));
		assertFalse(MeleeUIMobile.floatingJoystickStartsAt(351, 500, 1000, 1000));
		assertFalse(MeleeUIMobile.floatingJoystickStartsAt(200, 751, 1000, 1000));
	}

	@Test
	public void joystickRequiresAnIntentionalDragBeforeTakingOverAWorldTap() {
		assertFalse(MeleeUIMobile.joystickDragExceedsSlop(100, 100, 129, 100, 30));
		assertTrue(MeleeUIMobile.joystickDragExceedsSlop(100, 100, 130, 100, 30));
		assertTrue(MeleeUIMobile.joystickDragExceedsSlop(100, 100, 100, 131, 30));
	}

	@Test
	public void straightJoystickMovementDoesNotKeepResettingItsPath() {
		assertFalse(MeleeUIMobile.shouldIssueWalkOrder(true, 350_000_000L, 1, 0, 1, 0, false));
		assertTrue(MeleeUIMobile.shouldIssueWalkOrder(true, 600_000_000L, 1, 0, 1, 0, false));
	}

	@Test
	public void joystickTurnIssuesAnOrderAfterTheResponsiveMinimum() {
		assertFalse(MeleeUIMobile.shouldIssueWalkOrder(true, 119_000_000L, 0, 1, 1, 0, false));
		assertTrue(MeleeUIMobile.shouldIssueWalkOrder(true, 120_000_000L, 0, 1, 1, 0, false));
		assertTrue(MeleeUIMobile.shouldIssueWalkOrder(true, 0, 1, 0, 1, 0, true));
	}

	@Test
	public void tappedMobileSkillsKeepTheClassicTargetCommandPending() {
		assertTrue(MeleeUIMobile.shouldKeepClassicTargetPending(true, false, true));
		assertFalse(MeleeUIMobile.shouldKeepClassicTargetPending(true, true, true));
		assertFalse(MeleeUIMobile.shouldKeepClassicTargetPending(true, false, false));
		assertFalse(MeleeUIMobile.shouldKeepClassicTargetPending(false, false, true));
	}

	@Test
	public void classicHudShiftButtonDefaultsToTheTopRight() {
		assertTrue(MeleeUIMobile.defaultShiftCenterX(1000, 1000) > 500);
		assertTrue(MeleeUIMobile.defaultShiftCenterY(1000, 1000) > 500);
	}

	@Test
	public void oversizedSavedHudToggleDimensionsAreClamped() {
		assertTrue(MeleeUIMobile.clampHudToggleWidth(0.5f) <= 0.22f);
		assertTrue(MeleeUIMobile.clampHudToggleHeight(0.5f) <= 0.14f);
	}

	@Test
	public void savedControlLayoutDimensionsDecodeFromTenThousandthsBeforeApplying() {
		assertEquals(0.07f, GameOptions.decodeMobileControlLayoutValue(700), 0.0001f);
		assertEquals(0.46f, GameOptions.decodeMobileControlLayoutValue(4600), 0.0001f);
		assertEquals(1f, GameOptions.decodeMobileControlLayoutValue(12000));
		assertEquals(0f, GameOptions.decodeMobileControlLayoutValue(-1));
	}
}
