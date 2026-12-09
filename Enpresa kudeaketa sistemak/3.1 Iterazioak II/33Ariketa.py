import random

# Hiru dado jaurti (1etik 6ra bitarteko ausazko zenbakiak)
dado_1 = random.randint(1, 6)
dado_2 = random.randint(1, 6)
dado_3 = random.randint(1, 6)

# Lortutako balioak pantailan erakutsi
print(f"Dadoak: {dado_1}, {dado_2}, {dado_3}")

# Dadoen arteko berdintasunak aztertu
if dado_1 == dado_2 == dado_3:
    print("Hiru zenbakiak berdinak dira.")
elif dado_1 == dado_2 or dado_1 == dado_3 or dado_2 == dado_3:
    print("Bi zenbaki berdinak dira.")
else:
    print("Hiru zenbakiak desberdinak dira.")