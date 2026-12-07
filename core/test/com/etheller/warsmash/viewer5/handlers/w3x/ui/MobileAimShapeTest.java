package com.etheller.warsmash.viewer5.handlers.w3x.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.etheller.warsmash.viewer5.handlers.w3x.simulation.abilities.skills.CAbilityPointTargetSpellBase;
import com.etheller.warsmash.viewer5.handlers.w3x.simulation.abilities.skills.CAbilityTargetSpellBase;
import com.etheller.warsmash.viewer5.handlers.w3x.simulation.abilities.skills.CAbilityUnitOrPointTargetSpellBase;
import com.etheller.warsmash.viewer5.handlers.w3x.simulation.abilitybuilder.ability.CAbilityAbilityBuilderActiveFlexTarget;
import com.etheller.warsmash.viewer5.handlers.w3x.simulation.abilitybuilder.ability.CAbilityAbilityBuilderActivePointTarget;
import com.etheller.warsmash.viewer5.handlers.w3x.simulation.abilitybuilder.ability.CAbilityAbilityBuilderActiveUnitTarget;

public class MobileAimShapeTest {
	@Test
	public void explicitAbilityKindsSetTheCorrectMobileAimMode() {
		assertEquals(MobileAimShape.Shape.UNIT,
				MobileAimShape.explicitShapeFor(CAbilityTargetSpellBase.class, false, false, 0));
		assertEquals(MobileAimShape.Shape.POINT,
				MobileAimShape.explicitShapeFor(CAbilityPointTargetSpellBase.class, false, false, 0));
		assertEquals(MobileAimShape.Shape.AREA,
				MobileAimShape.explicitShapeFor(CAbilityPointTargetSpellBase.class, false, false, 250));
		assertEquals(MobileAimShape.Shape.FLEX,
				MobileAimShape.explicitShapeFor(CAbilityUnitOrPointTargetSpellBase.class, false, false, 0));
		assertEquals(MobileAimShape.Shape.UNIT,
				MobileAimShape.explicitShapeFor(CAbilityAbilityBuilderActiveUnitTarget.class, false, false, 0));
		assertEquals(MobileAimShape.Shape.POINT,
				MobileAimShape.explicitShapeFor(CAbilityAbilityBuilderActivePointTarget.class, false, false, 0));
	}

	@Test
	public void flexAbilityUsesItsCurrentTargetMode() {
		assertEquals(MobileAimShape.Shape.UNIT,
				MobileAimShape.explicitShapeFor(CAbilityAbilityBuilderActiveFlexTarget.class, true, false, 0));
		assertEquals(MobileAimShape.Shape.AREA,
				MobileAimShape.explicitShapeFor(CAbilityAbilityBuilderActiveFlexTarget.class, true, true, 250));
		assertEquals(MobileAimShape.Shape.NONE,
				MobileAimShape.explicitShapeFor(CAbilityAbilityBuilderActiveFlexTarget.class, false, false, 0));
		assertEquals(MobileAimShape.Shape.AROUND,
				MobileAimShape.explicitShapeFor(CAbilityAbilityBuilderActiveFlexTarget.class, false, false, 250));
	}
}
