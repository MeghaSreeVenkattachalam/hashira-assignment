import java.io.*;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import org.json.*;

public class Main {

    public static void main(String[] args) throws Exception {

        String content = new String(Files.readAllBytes(Paths.get("input.json")));
        JSONArray testCases = new JSONArray(content);

        for (int t = 0; t < testCases.length(); t++) {

            JSONObject obj = testCases.getJSONObject(t);
            JSONObject keys = obj.getJSONObject("keys");

            int k = keys.getInt("k");

            List<BigInteger> xValues = new ArrayList<>();
            List<BigInteger> yValues = new ArrayList<>();

            for (String key : obj.keySet()) {

                if (key.equals("keys")) continue;

                int x = Integer.parseInt(key);
                JSONObject root = obj.getJSONObject(key);

                int base = Integer.parseInt(root.getString("base"));
                String value = root.getString("value");

                BigInteger y = new BigInteger(value, base);

                xValues.add(BigInteger.valueOf(x));
                yValues.add(y);
            }

            BigInteger secret = BigInteger.ZERO;

            for (int i = 0; i < k; i++) {

                BigInteger xi = xValues.get(i);
                BigInteger yi = yValues.get(i);

                BigInteger numerator = BigInteger.ONE;
                BigInteger denominator = BigInteger.ONE;

                for (int j = 0; j < k; j++) {

                    if (i == j) continue;

                    BigInteger xj = xValues.get(j);

                    numerator = numerator.multiply(xj.negate());
                    denominator = denominator.multiply(xi.subtract(xj));
                }

                BigInteger li = numerator.divide(denominator);
                secret = secret.add(yi.multiply(li));
            }

            System.out.println("Secret for testcase " + (t + 1) + ": " + secret);
        }
    }
}