package HSBV.AccountOrg.converter;

public class NumberConverter {

    /// Convert to Double
    public static Double convertToDouble(String strNumber)
    throws IllegalArgumentException {

        if(strNumber == null || strNumber.isEmpty())
            throw new IllegalArgumentException("Pon un número, wey!");

        String number = strNumber.replace(",",".").trim();
        return Double.parseDouble(number);
    }

    /// is numeric?
    public static Boolean isNumeric(String strNumber){
        if(strNumber == null || strNumber.isEmpty())
            return false;

        String number = strNumber.replace(",",".");
        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }
}
