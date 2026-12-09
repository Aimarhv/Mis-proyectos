# 8. ariketa - bigarren mailako ekuazioa: a x² + b x + c = 0

# math behar dut erro karratua egiteko (sqrt)
import math

print("Ekuazioa: a x² + b x + c = 0")
a = float(input("Idatzi a: ").replace(",", "."))
b = float(input("Idatzi b: ").replace(",", "."))
c = float(input("Idatzi c: ").replace(",", "."))

if a == 0:
    # a 0 bada lehen mailakoa geratzen da: b x + c = 0 (7. ariketa bezala)
    if b == 0:
        if c == 0:
            print("Zenbaki guztiak dira soluzio.")
        else:
            print("Ekuazioak ez du soluziorik.")
    else:
        print("Soluzio bakarra: x =", -c / b)
else:
    # diskriminatzailea kalkulatu (erro barruan dagoena)
    d = b ** 2 - 4 * a * c
    if d < 0:
        # zenbaki negatiboaren errorik ez dago
        print("Ekuazioak ez du soluziorik.")
    elif d == 0:
        # erroa 0 da, beraz soluzio bat bakarrik
        x = -b / (2 * a)
        print("Soluzio bakarra: x =", x)
    else:
        # bi soluzio, bat + erabiliz eta bestea - erabiliz
        x1 = (-b + math.sqrt(d)) / (2 * a)
        x2 = (-b - math.sqrt(d)) / (2 * a)
        print("Bi soluzio: x1 =", x1, "eta x2 =", x2)