function countVowels(input) {
    let chars = input.split('');
    let vowelCount = 0;
    let vowels = ['a','e','i','o','u','A','E','I','O','U']
    chars.forEach((letter) => {
        if (vowels.includes(letter)) {
            vowelCount++;
        }
    })
    return vowelCount;
}

console.log(countVowels("The quick brown fox jumps over the lazy dog"));
console.log(countVowels("aAAaoUifjf")); //should be 7