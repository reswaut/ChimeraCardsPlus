package chimeracardsplus.helpers;

import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.AbstractCard.CardColor;
import com.megacrit.cardcrawl.cards.AbstractCard.CardTags;
import com.megacrit.cardcrawl.cards.red.Defend_Red;
import com.megacrit.cardcrawl.cards.red.Strike_Red;
import com.megacrit.cardcrawl.helpers.CardLibrary;

import java.util.EnumMap;
import java.util.Map;

public class StarterCardHelper {
    private static final Map<CardColor, String> strikeMap = new EnumMap<>(CardColor.class);
    private static final Map<CardColor, String> defendMap = new EnumMap<>(CardColor.class);

    private static void initializeColorMap() {
        if (!strikeMap.isEmpty()) {
            return;
        }
        for (AbstractCard card : CardLibrary.getAllCards()) {
            if (card.hasTag(CardTags.STARTER_STRIKE)) {
                strikeMap.put(card.color, card.cardID);
            }
            if (card.hasTag(CardTags.STARTER_DEFEND)) {
                defendMap.put(card.color, card.cardID);
            }
        }
    }

    public static AbstractCard getStarterStrike(CardColor color) {
        initializeColorMap();
        if (strikeMap.containsKey(color)) {
            return CardLibrary.getCopy(strikeMap.get(color));
        }
        return new Strike_Red();
    }

    public static AbstractCard getStarterDefend(CardColor color) {
        initializeColorMap();
        if (defendMap.containsKey(color)) {
            return CardLibrary.getCopy(defendMap.get(color));
        }
        return new Defend_Red();
    }
}
