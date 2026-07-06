cabe= float (input())
caixa = input()

A = float(caixa.split()[0])
L = float(caixa.split()[1])
P = float(caixa.split()[2])

if(cabe <=A and cabe <= L and cabe <= P):
    print("S")
else:
    print("N")