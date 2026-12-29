package chimeracardsplus.cardmods.rare;

import basemod.abstracts.AbstractCardModifier;
import chimeracardsplus.ChimeraCardsPlus;
import chimeracardsplus.actions.FillHandAction;
import chimeracardsplus.cardmods.AbstractAugmentPlus;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.AbstractCard.CardColor;
import com.megacrit.cardcrawl.cards.AbstractCard.CardRarity;
import com.megacrit.cardcrawl.cards.AbstractCard.CardTags;
import com.megacrit.cardcrawl.cards.AbstractCard.CardType;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.localization.UIStrings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LovingMod extends AbstractAugmentPlus {
    public static final String ID = ChimeraCardsPlus.makeID(LovingMod.class.getSimpleName());
    private static final UIStrings uiStrings = CardCrawlGame.languagePack.getUIString(ID);
    private static final String[] TEXT = uiStrings.TEXT;
    private static final String[] CARD_TEXT = uiStrings.EXTRA_TEXT;
    private static final Map<CardColor, List<String>> cardPools = new HashMap<>();

    private static List<String> getCardPool(AbstractPlayer player) {
        return cardPools.computeIfAbsent(player.getCardColor(), color -> {
            List<String> ids = new ArrayList<>();
            for (AbstractCard card : CardLibrary.getAllCards()) {
                if (card.color == color || card.color == CardColor.COLORLESS || card.color == CardColor.CURSE) {
                    continue;
                }
                if (card.type != CardType.ATTACK && card.type != CardType.SKILL && card.type != CardType.POWER) {
                    continue;
                }
                if (card.rarity != CardRarity.COMMON && card.rarity != CardRarity.UNCOMMON && card.rarity != CardRarity.RARE) {
                    continue;
                }
                if (card.hasTag(CardTags.HEALING)) {
                    continue;
                }
                ids.add(card.cardID);
            }
            return ids;
        });
    }

    @Override
    public void onInitialApplication(AbstractCard card) {
        card.exhaust = true;
        card.cost += 1;
        card.costForTurn = card.cost;
    }

    @Override
    public boolean validCard(AbstractCard abstractCard) {
        return cardCheck(abstractCard, c -> c.cost >= 0 && (c.type == CardType.ATTACK || c.type == CardType.SKILL) && doesntUpgradeCost() && notExhaust(c));
    }

    @Override
    public void onUpgradeCheck(AbstractCard card) {
        card.initializeDescription();
    }

    @Override
    public void onUse(AbstractCard card, AbstractCreature target, UseCardAction action) {
        List<String> cardIDs = getCardPool(AbstractDungeon.player);
        if (cardIDs.isEmpty()) {
            return;
        }
        boolean upgraded = card.timesUpgraded != 0 || card.upgraded;
        addToBot(new FillHandAction(() -> {
            AbstractCard randomCard = CardLibrary.getCopy(cardIDs.get(AbstractDungeon.cardRandomRng.random(cardIDs.size() - 1)));
            if (upgraded && randomCard.canUpgrade()) {
                randomCard.upgrade();
            }
            return randomCard;
        }));
    }

    @Override
    public String getPrefix() {
        return TEXT[0];
    }

    @Override
    public String getSuffix() {
        return TEXT[1];
    }

    @Override
    public String getAugmentDescription() {
        return TEXT[2];
    }

    @Override
    public String modifyDescription(String rawDescription, AbstractCard card) {
        return insertAfterText(rawDescription, card.upgraded ? CARD_TEXT[1] : CARD_TEXT[0]);
    }

    @Override
    public AugmentRarity getModRarity() {
        return AugmentRarity.RARE;
    }

    @Override
    public AbstractCardModifier makeCopy() {
        return new LovingMod();
    }

    @Override
    public String identifier(AbstractCard card) {
        return ID;
    }

    @Override
    public AugmentBonusLevel getModBonusLevel() {
        return AugmentBonusLevel.NORMAL;
    }
}
