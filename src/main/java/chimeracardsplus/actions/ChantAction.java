package chimeracardsplus.actions;

import basemod.BaseMod;
import chimeracardsplus.ChimeraCardsPlus;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.cards.CardGroup.CardGroupType;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.UIStrings;

public class ChantAction extends AbstractGameAction {
    private static final String ID = ChimeraCardsPlus.makeID(ChantAction.class.getSimpleName());
    private static final UIStrings uiStrings = CardCrawlGame.languagePack.getUIString(ID);
    private static final String[] TEXT = uiStrings.TEXT;
    private boolean first = true;
    private final int amount;

    public ChantAction(int amount) {
        this.amount = amount;
    }

    @Override
    public void update() {
        if (first) {
            first = false;
            int realAmount = Math.min(amount, AbstractDungeon.player.drawPile.size());
            if (realAmount == 0) {
                isDone = true;
                return;
            }
            if (realAmount == 1) {
                moveToHandOrDiscard(AbstractDungeon.player.drawPile.getTopCard());
                isDone = true;
                return;
            }

            CardGroup tmpGroup = new CardGroup(CardGroupType.UNSPECIFIED);
            for (int i = 0; i < realAmount; ++i) {
                tmpGroup.addToTop(AbstractDungeon.player.drawPile.group.get(AbstractDungeon.player.drawPile.size() - i - 1));
            }
            AbstractDungeon.gridSelectScreen.open(tmpGroup, 1, false, TEXT[0]);
            return;
        }
        if (!AbstractDungeon.gridSelectScreen.selectedCards.isEmpty()) {
            for (AbstractCard c : AbstractDungeon.gridSelectScreen.targetGroup.group) {
                if (AbstractDungeon.gridSelectScreen.selectedCards.contains(c)) {
                    moveToHandOrDiscard(c);
                } else {
                    AbstractDungeon.player.drawPile.moveToDiscardPile(c);
                }
            }
            AbstractDungeon.gridSelectScreen.selectedCards.clear();
        }
        isDone = true;
    }

    private void moveToHandOrDiscard(AbstractCard card) {
        if (AbstractDungeon.player.hand.size() >= BaseMod.MAX_HAND_SIZE) {
            AbstractDungeon.player.drawPile.moveToDiscardPile(card);
            AbstractDungeon.player.createHandIsFullDialog();
        } else {
            AbstractDungeon.player.drawPile.moveToHand(card);
        }
    }
}
