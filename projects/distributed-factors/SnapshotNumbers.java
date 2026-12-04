// Numeric parsing methods from the course implementation (FastUtils.java).
// Inputs are already-delimited ordinary decimal fields in the snapshot schema.
final class SnapshotNumbers {
    public static long parseLong(byte[] bytes, int start, int end) {
        long result = 0;
        for (int i = start; i < end; i++) {

            result = result * 10 + (bytes[i] - '0');
        }
        return result;
    }

    public static double parseDouble(byte[] bytes, int start, int end) {
        if (start >= end) return 0.0;
        long res = 0;
        int dot = -1;
        boolean negative = false;
        int i = start;

        if (bytes[i] == '-') { negative = true; i++; }

        for (; i < end; i++) {
            byte b = bytes[i];
            if (b == '.') {
                dot = i;
            } else {
                res = res * 10 + (b - '0');
            }
        }

        double val = (double) res;

        if (dot != -1) {
            int decimalDigits = end - 1 - dot;

            if (decimalDigits == 1) val /= 10.0;
            else if (decimalDigits == 2) val /= 100.0;
            else if (decimalDigits == 3) val /= 1000.0;
            else if (decimalDigits == 4) val /= 10000.0;
            else {

                double div = 1.0;
                for(int k=0; k<decimalDigits; k++) div *= 10.0;
                val /= div;
            }
        }
        return negative ? -val : val;
    }

    public static int nextComma(byte[] bytes, int start, int limit) {
        for (int i = start; i < limit; i++) {
            if (bytes[i] == ',') return i;
        }
        return limit;
    }
}
