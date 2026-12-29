package chimeracardsplus.actions;

import chimeracardsplus.helpers.Constants;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.utility.NewQueueCardAction;
import com.megacrit.cardcrawl.actions.utility.UnlimboAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.AbstractCard.CardRarity;
import com.megacrit.cardcrawl.cards.AbstractCard.CardTags;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.CardLibrary;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class PlayRandomCardAction extends AbstractGameAction {
    private static final List<String> cardIDs = new ArrayList<>(Constants.EXPECTED_CARDS);

    public static void buildPool() {
        if (!cardIDs.isEmpty()) {
            return;
        }
        for (AbstractCard card : CardLibrary.getAllCards()) {
            String className = card.getClass().getName();
            if (Stream.of("com.megacrit.cardcrawl.cards.red",
                    "com.megacrit.cardcrawl.cards.green",
                    "com.megacrit.cardcrawl.cards.blue",
                    "com.megacrit.cardcrawl.cards.purple",
                    "com.megacrit.cardcrawl.cards.colorless").noneMatch(className::startsWith)) {
                continue;
            }
            if (card.rarity == CardRarity.SPECIAL || card.cost < 0 || card.hasTag(CardTags.HEALING)) {
                continue;
            }
            cardIDs.add(card.cardID);
        }
    }

    @Override
    public void update() {
        buildPool();
        if (cardIDs.isEmpty()) {
            isDone = true;
            return;
        }

        String cardID = cardIDs.get(AbstractDungeon.cardRandomRng.random(cardIDs.size() - 1));
        AbstractCard card = CardLibrary.getCopy(cardID);

        card.purgeOnUse = true;
        AbstractDungeon.player.limbo.group.add(card);
        card.current_y = -200.0F * Settings.scale;
        card.target_x = Settings.WIDTH / 2.0F + 200.0F * Settings.xScale;
        card.target_y = Settings.HEIGHT / 2.0F;
        card.targetAngle = 0.0F;
        card.lighten(false);
        card.drawScale = 0.12F;
        card.targetDrawScale = 0.75F;
        card.applyPowers();

        addToTop(new NewQueueCardAction(card, true, false, true));
        addToTop(new UnlimboAction(card));
        if (Settings.FAST_MODE) {
            addToTop(new WaitAction(Settings.ACTION_DUR_FASTER));
        } else {
            addToTop(new WaitAction(Settings.ACTION_DUR_MED));
        }
        isDone = true;
    }
}
