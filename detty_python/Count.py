sentence = input("Enter a sentence: ")

words = sentence.split()
counter = 0

for word in words:
    word = ''.join(character for character in word if character.isalpha())

    if len(word) > 5:
        counter += 1

print("Words longer than 5 letters:", counter)
