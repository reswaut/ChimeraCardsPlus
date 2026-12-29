package chimeracardsplus.actions;

import basemod.BaseMod;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

public class RandomCardsFromDiscardToHandAction extends AbstractGameAction {
    private final int count;

    public RandomCardsFromDiscardToHandAction(int count) {
        this.count = count;
    }

    @Override
    public void update() {
        for (int i = 0; i < count && !AbstractDungeon.player.discardPile.isEmpty(); ++i) {
            if (AbstractDungeon.player.hand.size() >= BaseMod.MAX_HAND_SIZE) {
                AbstractDungeon.player.createHandIsFullDialog();
                break;
            }
            AbstractCard card = AbstractDungeon.player.discardPile.getRandomCard(AbstractDungeon.cardRandomRng);
            AbstractDungeon.player.discardPile.moveToHand(card);
        }
        isDone = true;
    }
}
