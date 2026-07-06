import math
from math import sqrt
entrada = input()
a = float(entrada.split()[0])
b = float(entrada.split()[1])
c = float(entrada.split()[2])

delta = pow(b, 2.) - 4.*a*c

if (a==0 or delta < 0.):
    print("nao ha raiz real")

elif (delta == 0.):
    x = (-1.*b)/(2.*a)
    print ("%.4f"%x)

else:
    raiz = sqrt(delta)
    x1= (-1.*b + raiz) / (2.*a)
    x2 = (-1.*b - raiz) / (2.*a)
    print ("%.4f %.4f"%(x1, x2))