// YOUR NAME: Katelyn Ho
// COLLABORATORS: 
// DATE: 6/30/2026

public class Main
{
    //ascii art credit: http://www.oocities.org/spunk1111/bodypart.htm
    static String ASCII_ART_0 = "    .----.    .----.  ",
            ASCII_ART_1 = "   (  --  \\  /  --  )",
            ASCII_ART_2 = "          |  |        ",
            ASCII_ART_3 = "         _/  \\_      ",
            ASCII_ART_4 = "        (_    _)      ",
            ASCII_ART_5 = "     ,    `--`    ,   ",
            ASCII_ART_6 = "     \\'-.______.-'/  ",
            ASCII_ART_7 = "      \\          /   ",
            ASCII_ART_8 = "       '.--..--.'     ",
            ASCII_ART_9 = "         `\"\"\"\"\"` ",
            ASCII_CREDIT = "   ascii art by: jgs    ";
    static String TITLE_USA = "UNITED STATES OF AMERICA",
            TITLE_EAC = "EMPLOYMENT AUTHORIZATION CARD";
    static String LABEL_SURNAME = "Surname", LABEL_GIVEN_NAME = "Given Name", LABEL_USCIS_NUM = "USCIS#",
            LABEL_CATEGORY = "Category", LABEL_CARD_NUM = "Card#", LABEL_BIRTH_COUNTRY = "Country of Birth",
            LABEL_TERMS_CONDITIONS = "Terms and Conditions", LABEL_BIRTH_DATE = "Date of Birth",
            LABEL_SEX = "Sex", LABEL_VALID_DATE = "Valid From:", LABEL_EXPIRE_DATE = "Card Expires:",
            LABEL_REENTRY_DISCLAIMER = "NOT VALID FOR REENTRY TO U.S.";
    public static void main(String[] args)
    {
        //DECLARATION SECTION
        //complete fields
        String surname, givenName, category, cardNum, birthCountry, termsAndConditions;
        char sex;


        //parts of fields
        String birthMonth;
        int uscisNum1, uscisNum2, uscisNum3, birthDay, birthYear,
                validDay, validMonth, validYear, expireMonth, expireDay, expireYear;

        //extra vars to help with formatting of Strings (not raw data like above vars)
        String uscisNum, dateOfBirth, validDate, expireDate;

        //INITIALIZATION SECTION
        surname = UtilityBelt.readString("Surname: ", 2, 50);
        givenName = UtilityBelt.readString("Given Name: ", 2, 50);
        uscisNum1 = UtilityBelt.readInt("First three digits of USCIS number: ", 000, 999);
        uscisNum2 = UtilityBelt.readInt("Second three digits of USCIS number: ", 000, 999);
        uscisNum3 = UtilityBelt.readInt("Third three digits of USCIS number: ", 000, 999);
        category = UtilityBelt.readString("Category: ", 3, 3);
        cardNum = UtilityBelt.readString("Card Number: ", 13, 13);
        birthCountry = UtilityBelt.readString("Birth Country: ", 3, 20);
        termsAndConditions = UtilityBelt.readString("Terms and Conditions: ", 4, 25);

        birthDay = UtilityBelt.readInt("Birth day: ", 1, 31);
        birthMonth = UtilityBelt.readString("Birth month: ", 3, 3);
        birthYear = UtilityBelt.readInt("Birth year: ", 0000, 2026);

        sex = UtilityBelt.readChar("Enter sex: ", "MFmf");

        validMonth = UtilityBelt.readInt("Month valid from: ", 1, 12);
        validDay = UtilityBelt.readInt("Day valid from: ", 1, 31);
        validYear = UtilityBelt.readInt("Valid year from: ", 0000, 2026);

        expireMonth = UtilityBelt.readInt("Month expires: ", 1, 12);;
        expireDay = UtilityBelt.readInt("Day expires: ", 1, 31);
        expireYear = UtilityBelt.readInt("Year expires: ", 0000, 3000);


        //Strings to help clean up long printf's below
        uscisNum = String.format("%03d-%03d-%03d", uscisNum1, uscisNum2, uscisNum3);
        dateOfBirth = String.format("%02d %s %d", birthDay, birthMonth, birthYear);
        validDate = Main.formatDate(validMonth, validDay, validYear);
        expireDate = Main.formatDate(expireMonth, expireDay, expireYear);


        //INPUT + CALCULATION SECTION
        //N/A







        //OUTPUT SECTION
        System.out.println(Main.formatCard(surname, givenName,
                category,  cardNum,  birthCountry,
                termsAndConditions,  sex,  uscisNum,
                dateOfBirth,  validDate,  expireDate));
        /**System.out.printf("╔══════════════════════════════════════════════════════════════════════╗%n");
        System.out.printf("║%35s%35s║%n", TITLE_USA, "");
        System.out.printf("║%60s%10s║%n", TITLE_EAC, "");
        System.out.printf("║%-25s%-45s║%n", "", LABEL_SURNAME);
        System.out.printf("║%-25s%-45s║%n", "", surname);
        System.out.printf("║%-25s%-45s║%n", ASCII_ART_0, LABEL_GIVEN_NAME);
        System.out.printf("║%-25s%-45s║%n", ASCII_ART_1, givenName);
        System.out.printf("║%-25s%-15s%-15s%-15s║%n", ASCII_ART_2, LABEL_USCIS_NUM, LABEL_CATEGORY, LABEL_CARD_NUM);
        System.out.printf("║%-25s%-15s%-15s%-15s║%n", ASCII_ART_3, uscisNum, category, cardNum);
        System.out.printf("║%-25s%-45s║%n", ASCII_ART_4, LABEL_BIRTH_COUNTRY);
        System.out.printf("║%-25s%-45s║%n", ASCII_ART_5, birthCountry);
        System.out.printf("║%-25s%-45s║%n", ASCII_ART_6, LABEL_TERMS_CONDITIONS);
        System.out.printf("║%-25s%-45s║%n", ASCII_ART_7, termsAndConditions);
        System.out.printf("║%-25s%-15s%-30s║%n", ASCII_ART_8, LABEL_BIRTH_DATE, LABEL_SEX);
        System.out.printf("║%-25s%-15s%-30s║%n", ASCII_ART_9, dateOfBirth, sex);
        System.out.printf("║%-25s%-15s%-30s║%n", "", LABEL_VALID_DATE, validDate);
        System.out.printf("║%-25s%-15s%-30s║%n", "", LABEL_EXPIRE_DATE, expireDate);
        System.out.printf("║%-25s%-45s║%n", ASCII_CREDIT, LABEL_REENTRY_DISCLAIMER);
        System.out.printf("╚══════════════════════════════════════════════════════════════════════╝%n");
         **/
    }

    public static String formatCard(String surname, String givenName,
                                    String category, String cardNum, String birthCountry,
                                    String termsAndConditions, char sex, String uscisNum,
                                    String dateOfBirth, String validDate, String expireDate){
        String card;
        card = String.format("╔══════════════════════════════════════════════════════════════════════╗%n");
        card += String.format("║%35s%35s║%n", TITLE_USA, "");
        card += String.format("║%60s%10s║%n", TITLE_EAC, "");
        card += String.format("║%-25s%-45s║%n", "", LABEL_SURNAME);
        card += String.format("║%-25s%-45s║%n", "", surname);
        card += String.format("║%-25s%-45s║%n", ASCII_ART_0, LABEL_GIVEN_NAME);
        card += String.format("║%-25s%-45s║%n", ASCII_ART_1, givenName);
        card += String.format("║%-25s%-15s%-15s%-15s║%n", ASCII_ART_2, LABEL_USCIS_NUM, LABEL_CATEGORY, LABEL_CARD_NUM);
        card += String.format("║%-25s%-15s%-15s%-15s║%n", ASCII_ART_3, uscisNum, category, cardNum);
        card += String.format("║%-25s%-45s║%n", ASCII_ART_4, LABEL_BIRTH_COUNTRY);
        card += String.format("║%-25s%-45s║%n", ASCII_ART_5, birthCountry);
        card += String.format("║%-25s%-45s║%n", ASCII_ART_6, LABEL_TERMS_CONDITIONS);
        card += String.format("║%-25s%-45s║%n", ASCII_ART_7, termsAndConditions);
        card += String.format("║%-25s%-15s%-30s║%n", ASCII_ART_8, LABEL_BIRTH_DATE, LABEL_SEX);
        card += String.format("║%-25s%-15s%-30s║%n", ASCII_ART_9, dateOfBirth, sex);
        card += String.format("║%-25s%-15s%-30s║%n", "", LABEL_VALID_DATE, validDate);
        card += String.format("║%-25s%-15s%-30s║%n", "", LABEL_EXPIRE_DATE, expireDate);
        card += String.format("║%-25s%-45s║%n", ASCII_CREDIT, LABEL_REENTRY_DISCLAIMER);
        card += String.format("╚══════════════════════════════════════════════════════════════════════╝%n");

        return card;
    }

    public static String formatDate(int month, int day, int year){
        String date = String.format("%02d/%02d/%4d", month, day, year);
        return date;
    }

}