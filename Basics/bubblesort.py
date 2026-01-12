number = [20, 5, 79, 65, 90, 100, 1, 67]
for j in range(len(number) - 1):
    for i in range(len(number) - 1):
        if number[i] > number[i + 1]:
            temp = number[i]
            number[i] = number[i + 1]
            number[i + 1] = temp
print(number)
