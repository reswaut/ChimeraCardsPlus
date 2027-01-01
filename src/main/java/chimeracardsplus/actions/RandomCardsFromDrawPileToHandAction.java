package chimeracardsplus.actions;

import basemod.BaseMod;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class RandomCardsFromDrawPileToHandAction extends AbstractGameAction {
    private final Predicate<AbstractCard> filter;

    public RandomCardsFromDrawPileToHandAction(int amount, Predicate<AbstractCard> filter) {
        this.amount = amount;
        this.filter = filter;
    }

    @Override
    public void update() {
        List<AbstractCard> candidates = AbstractDungeon.player.drawPile.group.stream().filter(filter::test).collect(Collectors.toList());
        int trueCount = Math.min(candidates.size(), amount);
        for (int i = 0; i < trueCount; ++i) {
            AbstractCard card = candidates.remove(AbstractDungeon.cardRandomRng.random(candidates.size() - 1));
            if (AbstractDungeon.player.hand.size() >= BaseMod.MAX_HAND_SIZE) {
                AbstractDungeon.player.createHandIsFullDialog();
                break;
            }
            AbstractDungeon.player.drawPile.moveToHand(card);
        }
        isDone = true;
    }
}
