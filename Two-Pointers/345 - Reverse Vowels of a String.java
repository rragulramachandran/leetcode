
class Solution {
    public String reverseVowels(String s) {

        List<Character> vowels = Arrays.asList(
            'a','e','i','o','u',
            'A','E','I','O','U'
        );

        List<Integer> indices = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        char[] arr = s.toCharArray();

        for (int i = 0; i < s.length(); i++) {
            if (vowels.contains(arr[i])) {
                sb.append(arr[i]);
                indices.add(i);
            }
        }

        char[] vowelsArr = sb.reverse().toString().toCharArray();

        int i = 0;

        for (int index : indices) {
            arr[index] = vowelsArr[i];
            i++;
        }

        return new String(arr);
    }
}
