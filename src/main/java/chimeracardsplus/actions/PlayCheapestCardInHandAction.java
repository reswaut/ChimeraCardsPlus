package chimeracardsplus.actions;

import chimeracardsplus.helpers.Constants;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.utility.NewQueueCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import java.util.ArrayList;
import java.util.List;

public class PlayCheapestCardInHandAction extends AbstractGameAction {
    private final AbstractCard card;

    public PlayCheapestCardInHandAction(AbstractCard card) {
        this.card = card;
    }

    @Override
    public void update() {
        List<AbstractCard> playableCards = new ArrayList<>(Constants.DEFAULT_LIST_SIZE);
        int lowestCost = Integer.MAX_VALUE;
        for (AbstractCard c : AbstractDungeon.player.hand.group) {
            if (!card.equals(c) && c.costForTurn >= 0) {
                playableCards.add(c);
                lowestCost = Math.min(lowestCost, c.costForTurn);
            }
        }
        if (playableCards.isEmpty()) {
            isDone = true;
            return;
        }

        List<AbstractCard> cheapestCards = new ArrayList<>(Constants.DEFAULT_LIST_SIZE);
        for (AbstractCard c : playableCards) {
            if (c.costForTurn == lowestCost) {
                cheapestCards.add(c);
            }
        }
        AbstractCard c = cheapestCards.get(AbstractDungeon.cardRandomRng.random(cheapestCards.size() - 1));
        addToTop(new NewQueueCardAction(c, true, false, true));
        isDone = true;
    }
}
