entrada = input()
a = float(entrada.split()[0])
b = float(entrada.split()[1])
c = float(entrada.split()[2])
d = float(entrada.split()[3])

if (a>=b and b>=c and c>=d or a<=b and b<=c and c<=d):
    print("SIM")

else:
    print("NAO")