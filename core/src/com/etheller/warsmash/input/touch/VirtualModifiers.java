package com.etheller.warsmash.input.touch;

/**
 * The on-screen Shift for touch play. It can be held momentarily or latched, so orders and selections given with
 * other fingers meanwhile are queued or added.
 */
public final class VirtualModifiers {
	public enum ShiftState {
		OFF, HELD, TOGGLED
	}

	private static volatile boolean shiftHeld;
	private static volatile boolean shiftToggled;
	private static volatile boolean penButtonShift;
	private static volatile boolean penButtonCtrl;

	private VirtualModifiers() {
	}

	public static boolean isShiftDown() {
		return thisShiftDown() || penButtonShift;
	}

	public static ShiftState getShiftState() {
		return shiftHeld ? ShiftState.HELD : shiftToggled ? ShiftState.TOGGLED : ShiftState.OFF;
	}

	public static boolean isControlDown() {
		return penButtonCtrl;
	}

	/** The pen's side button acts as Shift or Ctrl while it is held, as the player chose; as drag it is no key. */
	static void setPenButtonHeld(final boolean held, final PenButton mode) {
		penButtonShift = held && (mode == PenButton.SHIFT);
		penButtonCtrl = held && (mode == PenButton.CTRL);
	}

	/** What is held now, to give a click later the way it was meant when it was made. */
	static int snapshot() {
		return (shiftHeld ? 1 : 0) | (penButtonShift ? 2 : 0) | (penButtonCtrl ? 4 : 0)
				| (shiftToggled ? 8 : 0);
	}

	static void restore(final int held) {
		shiftHeld = (held & 1) != 0;
		penButtonShift = (held & 2) != 0;
		penButtonCtrl = (held & 4) != 0;
		shiftToggled = (held & 8) != 0;
	}

	static void setShiftHeld(final boolean held) {
		shiftHeld = held;
	}

	static void setShiftToggled(final boolean toggled) {
		shiftToggled = toggled;
	}

	private static boolean thisShiftDown() {
		return shiftHeld || shiftToggled;
	}
}
