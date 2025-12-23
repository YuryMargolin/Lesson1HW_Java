public class HW_method {
    public static void main(String[] args) {
        printMaxMinValues();
    }
    public static void printMaxMinValues(){
        /*
        byte resMaxByteExample = -1;
        while (resMaxByteExample < 0) {
            resMaxByteExample--;
        }
         */
        byte resMinByte = 1;
        while (resMinByte > 0) {
            resMinByte++;
        }
        byte resMaxByte = (byte)(resMinByte-1);

        short resMinShort = 1;
        while (resMinShort > 0) {
            resMinShort++;
        }
        short resMaxShort = (short)(resMinShort-1);

        int resMinInt = 1;
        while (resMinInt > 0) {
            resMinInt++;
        }
        int resMaxInt = resMinInt-1;

        char resMinChar = 0;
        char resMaxChar = (char)(resMinChar-1);

        System.out.printf("""
                        Min and max values of primitives (byte,int,short,char):
                        byte: minByte: %d, maxByte: %d
                        short: minShort: %d, maxShort: %d
                        int: minInt: %d, maxInt: %d
                        char: minChar: %c, maxChar: %c
                        char(int): minCharInt: %d, maxCharInt: %d
                        """,
                resMinByte,resMaxByte,resMinShort,resMaxShort,resMinInt,resMaxInt,resMinChar,resMaxChar, (int)resMinChar, (int)resMaxChar
        );
    }
}
