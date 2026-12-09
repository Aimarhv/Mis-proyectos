
a = float(input("Sartu a koefizientea: "))
b = float(input("Sartu b koefizientea: "))

if a != 0:
    # Soluzio bakarra: x = -b / a
    x = -b / a
    print(f"Soluzio bakarra: x = {x}")
elif b == 0:
    # 0 x + 0 = 0 -> zenbaki guztiak dira soluzio
    print("Zenbaki guztiak dira soluzio.")
else:
    # 0 x + b = 0, b != 0 -> ezinezkoa
    print("Ekuazioak ez du soluziorik.")