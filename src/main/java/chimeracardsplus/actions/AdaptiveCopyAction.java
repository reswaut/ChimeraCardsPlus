package chimeracardsplus.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndAddToDiscardEffect;

public class AdaptiveCopyAction extends AbstractGameAction {
    private final AbstractCard card;

    public AdaptiveCopyAction(AbstractCard card) {
        this.card = card;
    }

    @Override
    public void update() {
        AbstractCard copy = card.makeStatEquivalentCopy();
        copy.freeToPlayOnce = false;
        copy.purgeOnUse = false;
        copy.exhaustOnUseOnce = false;
        copy.inBottleFlame = false;
        copy.inBottleLightning = false;
        copy.inBottleTornado = false;

        copy.cost = 0;
        copy.costForTurn = 0;
        copy.isCostModified = true;

        AbstractDungeon.effectList.add(new ShowCardAndAddToDiscardEffect(copy));

        isDone = true;
    }
}
