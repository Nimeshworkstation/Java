num = int(input("what is the number ? "))
counter = 0
for i in range(1, num + 1):
    if num % i == 0:
        breakpoint()
        counter = counter + 1

if counter == 2:
    print("Prime")
else:
    print("not prime")
