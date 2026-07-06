entrada = input()
a = float(entrada.split()[0])
b = float(entrada.split()[1])
c = float(entrada.split()[2])
d = float(entrada.split()[3])

if(a != c ):
    print("concorrentes")

elif(a == c and b == d):
    print("coincidentes")

else:
    print("paralelas")
