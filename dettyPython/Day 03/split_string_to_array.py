#A function to split a string and convert it into an array of words

def split_words(sentence):
    words = sentence.split(" ")
    return words;

  
  
sentence = "I love programming"
  
result = split_words(sentence)
  
for count in range(len(result)):
    print(result[count])

  
