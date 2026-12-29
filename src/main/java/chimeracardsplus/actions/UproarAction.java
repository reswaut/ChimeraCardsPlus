package chimeracardsplus.actions;

import chimeracardsplus.helpers.Constants;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.PlayTopCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.AbstractCard.CardType;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import java.util.ArrayList;
import java.util.List;

public class UproarAction extends AbstractGameAction {
    @Override
    public void update() {
        List<AbstractCard> attacks = new ArrayList<>(Constants.DEFAULT_LIST_SIZE);
        for (AbstractCard card : AbstractDungeon.player.drawPile.group) {
            if (card.type == CardType.ATTACK && card.cost != -2) {
                attacks.add(card);
            }
        }

        target = AbstractDungeon.getCurrRoom().monsters.getRandomMonster(null, true, AbstractDungeon.cardRandomRng);
        if (target == null) {
            isDone = true;
            return;
        }

        AbstractCard chosen = attacks.get(AbstractDungeon.cardRandomRng.random(attacks.size() - 1));
        AbstractDungeon.player.drawPile.group.remove(chosen);
        AbstractDungeon.player.drawPile.group.add(chosen);
        addToTop(new PlayTopCardAction(target, false));
        isDone = true;
    }
}
