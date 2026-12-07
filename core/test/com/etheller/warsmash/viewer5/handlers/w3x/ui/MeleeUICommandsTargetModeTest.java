package com.etheller.warsmash.viewer5.handlers.w3x.ui;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.etheller.warsmash.util.War3ID;
import com.etheller.warsmash.viewer5.handlers.w3x.simulation.abilities.COrderButton.JassOrderButtonType;
import com.etheller.warsmash.viewer5.handlers.w3x.simulation.abilities.jass.CAbilityJass;
import com.etheller.warsmash.viewer5.handlers.w3x.simulation.abilities.jass.CAbilityOrderButtonJass;

public class MeleeUICommandsTargetModeTest {
	@Test
	public void targetOrderDoesNotBecomeImmediateWhenNoTargetValidationAlsoPasses() {
		final int orderId = 852231;
		final CAbilityJass ability = new CAbilityJass(1, War3ID.fromString("A000"), null);
		final CAbilityOrderButtonJass orderButton = new CAbilityOrderButtonJass(2, orderId);
		orderButton.setType(JassOrderButtonType.UNIT_TARGET);
		ability.addJassOrder(orderButton);

		assertTrue(ability.isTargetOrder(orderId));
		assertFalse(MeleeUICommands.shouldIssueImmediateOrder(ability, orderId, true));
	}

	@Test
	public void instantOrderRemainsImmediateWhenNoTargetValidationPasses() {
		final int orderId = 852231;
		final CAbilityJass ability = new CAbilityJass(1, War3ID.fromString("A000"), null);
		final CAbilityOrderButtonJass orderButton = new CAbilityOrderButtonJass(2, orderId);
		orderButton.setType(JassOrderButtonType.INSTANT_NO_TARGET);
		ability.addJassOrder(orderButton);

		assertFalse(ability.isTargetOrder(orderId));
		assertTrue(MeleeUICommands.shouldIssueImmediateOrder(ability, orderId, true));
	}
}
