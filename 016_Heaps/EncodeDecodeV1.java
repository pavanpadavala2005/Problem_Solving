
import java.util.HashMap;

public class EncodeDecodeV1 {
    private HashMap<Character, String> encode;
    private HashMap<String, Character> decode;

    public EncodeDecodeV1() {
        this.encode = new HashMap<>();
        this.decode = new HashMap<>();
    }

    public String encodeStr(String s) {
        this.encode.clear();
        this.decode.clear();

        HashMap<Character, Integer> freq = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        int n = freq.size();
        int req = 0;
        while ((1 << req) < n)
            req++;

        req = Math.max(1, req);

        int ctr = 0;
        for (char ch : freq.keySet()) {
            String binary = getBinary(ctr, req);
            this.encode.put(ch, binary);
            this.decode.put(binary, ch);
            ctr++;
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++)
            sb.append(this.encode.get(s.charAt(i)));

        return sb.toString();
    }

    public String decodeStr(String s) {
        if (s.isEmpty())
            return "";
        if (this.decode.isEmpty())
            return "";
        StringBuilder sb = new StringBuilder();
        int bits = this.encode.values().iterator().next().length();
        for (int i = 0; i < s.length(); i += bits) {
            sb.append(this.decode.get(s.substring(i, i + bits)));
        }
        return sb.toString();
    }

    private String getBinary(int num, int padding) {
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            sb.append(num & 1);
            num = num >> 1;
        }
        int n = sb.length();
        for (int i = 0; i < padding - n; i++)
            sb.append(0);
        return sb.reverse().toString();
    }

}
