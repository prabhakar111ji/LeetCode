import java.util.*;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s == null || words == null || words.length == 0 || words[0].length() == 0) {
            return result;
        }

        int wordLen = words[0].length();
        int wordCount = words.length;
        int totalLen = wordLen * wordCount;
        int n = s.length();

        if (n < totalLen) {
            return result;
        }

        Map<String, Integer> targetFreq = new HashMap<>();
        for (String w : words) {
            targetFreq.put(w, targetFreq.getOrDefault(w, 0) + 1);
        }

        for (int offset = 0; offset < wordLen; offset++) {
            Map<String, Integer> windowFreq = new HashMap<>();
            int left = offset;
            int matchedWords = 0;

            for (int right = offset; right + wordLen <= n; right += wordLen) {
                String word = s.substring(right, right + wordLen);

                if (targetFreq.containsKey(word)) {
                    windowFreq.put(word, windowFreq.getOrDefault(word, 0) + 1);
                    matchedWords++;

                    while (windowFreq.get(word) > targetFreq.get(word)) {
                        String leftWord = s.substring(left, left + wordLen);
                        windowFreq.put(leftWord, windowFreq.get(leftWord) - 1);
                        matchedWords--;
                        left += wordLen;
                    }

                    if (matchedWords == wordCount) {
                        result.add(left);
                        String leftWord = s.substring(left, left + wordLen);
                        windowFreq.put(leftWord, windowFreq.get(leftWord) - 1);
                        matchedWords--;
                        left += wordLen;
                    }
                } else {
                    windowFreq.clear();
                    matchedWords = 0;
                    left = right + wordLen;
                }
            }
        }

        return result;
    }
}
