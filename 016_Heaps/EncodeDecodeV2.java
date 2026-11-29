
import java.util.HashMap;

public class EncodeDecodeV2 {

    public EncodeDecodeV2() {
    }

    public String encode(String s) {
        if (s.isEmpty())
            return "";

        int strLen = s.length();

        HashMap<Character, Integer> charMap = new HashMap<>();
        for (int i = 0; i < strLen; i++)
            charMap.put(s.charAt(i), charMap.getOrDefault(s.charAt(i), 0) + 1);

        int bits = 0;
        while ((1 << bits) < charMap.size())
            bits++;
        bits = Math.max(1, bits);

        HashMap<Character, String> encodeMap = new HashMap<>();
        int ctr = 0;

        StringBuilder encodeMapStr = new StringBuilder();
        for (char ch : charMap.keySet()) {
            String charCode = getBinary(ctr++, bits);
            encodeMap.put(ch, charCode);

            encodeMapStr.append((int) ch);
            encodeMapStr.append(":");
            encodeMapStr.append(charCode + ",");
        }

        StringBuilder encodeString = new StringBuilder();
        for (int i = 0; i < strLen; i++)
            encodeString.append(encodeMap.get(s.charAt(i)));

        return charMap.size() + "|" + bits + "|" + encodeMapStr + "|" + encodeString;
    }

    public String decode(String s) {
        if (s.isEmpty())
            return "";

        String[] parts = s.split("\\|", 4);
        int charMapLen = Integer.parseInt(parts[0]);
        if (charMapLen == 0)
            return "";

        int bits = Integer.parseInt(parts[1]);
        HashMap<String, Character> decodeMap = new HashMap<>();

        String[] decodeArr = parts[2].split(",");
        for (String mapping : decodeArr) {
            String[] pair = mapping.split(":");

            String binary = pair[1];
            char ch = (char) Integer.parseInt(pair[0]);

            decodeMap.put(binary, ch);
        }

        String encodedStr = parts[3];

        StringBuilder decodedStr = new StringBuilder();
        for (int i = 0; i < encodedStr.length(); i += bits) {
            decodedStr.append(decodeMap.get(encodedStr.substring(i, i + bits)));
        }

        return decodedStr.toString();
    }

    private String getBinary(int num, int padding) {
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            sb.append(num & 1);
            num = num >> 1;
        }
        int n = sb.length();
        for (int i = 0; i < padding - n; i++)
            sb.append("0");
        return sb.reverse().toString();
    }
}