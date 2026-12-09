# Hiru zenbaki berdinak, bi berdinak edo desberdinak diren zehaztea

a = float(input("Sartu lehen zenbakia: "))
b = float(input("Sartu bigarren zenbakia: "))
c = float(input("Sartu hirugarren zenbakia: "))

if a == b == c:
    print("Hiru zenbakiak berdinak dira.")
elif a == b or a == c or b == c:
    print("Bi zenbaki berdinak dira.")
else:
    print("Hiru zenbakiak desberdinak dira.")