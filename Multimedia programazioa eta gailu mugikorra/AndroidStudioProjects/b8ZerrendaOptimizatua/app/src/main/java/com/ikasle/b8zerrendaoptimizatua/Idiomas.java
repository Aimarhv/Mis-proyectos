package com.ikasle.b8zerrendaoptimizatua;

// Hizkuntza bat eta esaldiaren itzulpena
public class Idiomas {

    private final String hizkuntza;
    private final String esaldia;

    public Idiomas(String hizkuntza, String esaldia) {
        this.hizkuntza = hizkuntza;
        this.esaldia = esaldia;
    }

    public String getHizkuntza() {
        return hizkuntza;
    }

    public String getEsaldia() {
        return esaldia;
    }

    // 30 hizkuntzen zerrenda
    public static Idiomas[] lortuDenak() {
        return new Idiomas[]{
                new Idiomas("Gaztelania", "No hay sábado sin sol, ni mofeta sin olor"),
                new Idiomas("Euskara", "Ez dago larunbatik eguzkirik gabe, ezta mofetarik usainik gabe"),
                new Idiomas("Ingelesa", "There is no Saturday without sun, nor skunk without smell"),
                new Idiomas("Alemana", "Es gibt keinen Samstag ohne Sonne und kein Stinktier ohne Geruch"),
                new Idiomas("Norvegiera", "Det finnes ingen lørdag uten sol, og ingen stinkdyr uten lukt"),
                new Idiomas("Frantsesa", "Il n'y a pas de samedi sans soleil, ni de mouffette sans odeur"),
                new Idiomas("Italiera", "Non c'è sabato senza sole, né moffetta senza odore"),
                new Idiomas("Portugesa", "Não há sábado sem sol, nem gambá sem cheiro"),
                new Idiomas("Katalana", "No hi ha dissabte sense sol, ni mofeta sense olor"),
                new Idiomas("Galiziera", "Non hai sábado sen sol, nin mofeta sen cheiro"),
                new Idiomas("Nederlandera", "Er is geen zaterdag zonder zon, en geen stinkdier zonder geur"),
                new Idiomas("Suediera", "Det finns ingen lördag utan sol, och ingen skunk utan lukt"),
                new Idiomas("Daniera", "Der er ingen lørdag uden sol, og intet stinkdyr uden lugt"),
                new Idiomas("Finlandiera", "Ei ole lauantaita ilman aurinkoa, eikä haisunäätää ilman hajua"),
                new Idiomas("Poloniera", "Nie ma soboty bez słońca ani skunksa bez zapachu"),
                new Idiomas("Txekiera", "Není sobota bez slunce ani skunk bez zápachu"),
                new Idiomas("Errumaniera", "Nu există sâmbătă fără soare, nici sconcs fără miros"),
                new Idiomas("Hungariera", "Nincs szombat napsütés nélkül, sem bűzös borz szag nélkül"),
                new Idiomas("Grekoa", "Δεν υπάρχει Σάββατο χωρίς ήλιο, ούτε μεφίτιδα χωρίς μυρωδιά"),
                new Idiomas("Errusiera", "Нет субботы без солнца и скунса без запаха"),
                new Idiomas("Ukrainera", "Немає суботи без сонця, ні скунса без запаху"),
                new Idiomas("Turkiera", "Güneşsiz cumartesi, kokusuz kokarca olmaz"),
                new Idiomas("Arabiera", "لا يوجد سبت بلا شمس، ولا ظربان بلا رائحة"),
                new Idiomas("Hebreera", "אין שבת בלי שמש, ואין בואש בלי ריח"),
                new Idiomas("Hindia", "धूप के बिना कोई शनिवार नहीं, और गंध के बिना कोई स्कंक नहीं"),
                new Idiomas("Txinera", "没有不出太阳的星期六，也没有不臭的臭鼬"),
                new Idiomas("Japoniera", "太陽のない土曜日はなく、においのないスカンクもいない"),
                new Idiomas("Koreera", "해 없는 토요일은 없고, 냄새 없는 스컹크도 없다"),
                new Idiomas("Esperantoa", "Ne estas sabato sen suno, nek mefito sen odoro"),
                new Idiomas("Irlandera", "Níl Satharn gan ghrian, ná scúnc gan bholadh")
        };
    }
}
