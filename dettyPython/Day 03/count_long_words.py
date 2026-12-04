# A method that counts words longer than five letters in a sentence



def count_long_words(sentence):

  words = sentence.split(" ")
  
  word_count = 0
  
  for count in range(len(words)):
  
    if len(words[count]) > 5:
      word_count += 1
      
  return word_count




sentence = input("Enter a sentence: ")
    
result = count_long_words(sentence)
  
print("Number of words longer than 5 letters: ", result);

