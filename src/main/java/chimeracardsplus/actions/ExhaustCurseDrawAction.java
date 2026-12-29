package chimeracardsplus.actions;

import chimeracardsplus.ChimeraCardsPlus;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.AbstractCard.CardType;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.cards.CardGroup.CardGroupType;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.UIStrings;

public class ExhaustCurseDrawAction extends AbstractGameAction {
    private static final String ID = ChimeraCardsPlus.makeID(ExhaustCurseDrawAction.class.getSimpleName());
    private static final UIStrings uiStrings = CardCrawlGame.languagePack.getUIString(ID);
    private static final String[] TEXT = uiStrings.TEXT;
    private boolean first = true;

    @Override
    public void update() {
        if (first) {
            first = false;
            CardGroup curses = new CardGroup(CardGroupType.UNSPECIFIED);
            for (AbstractCard c : AbstractDungeon.player.hand.group) {
                if (c.type == CardType.CURSE) {
                    curses.addToTop(c);
                }
            }
            if (curses.isEmpty()) {
                isDone = true;
                return;
            }
            if (curses.size() == 1) {
                exhaust(curses.getTopCard());
                isDone = true;
                return;
            }
            AbstractDungeon.gridSelectScreen.open(curses, 1, TEXT[0], false);
            return;
        }
        if (!AbstractDungeon.gridSelectScreen.selectedCards.isEmpty()) {
            for (AbstractCard c : AbstractDungeon.gridSelectScreen.selectedCards) {
                c.unhover();
                exhaust(c);
            }
            AbstractDungeon.gridSelectScreen.selectedCards.clear();
        }
        isDone = true;
    }

    private void exhaust(AbstractCard curse) {
        AbstractDungeon.player.hand.moveToExhaustPile(curse);
        AbstractDungeon.player.hand.refreshHandLayout();
        addToTop(new DrawCardAction(3));
    }
}
