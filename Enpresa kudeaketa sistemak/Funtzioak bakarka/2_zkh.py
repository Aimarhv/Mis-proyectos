def zkh(a, b):
    """Bi zenbaki osoren zatitzaile komunik handiena (Euklidesen algoritmoa)."""
    a, b = abs(a), abs(b)
    while b != 0:
        a, b = b, a % b
    return a


if __name__ == "__main__":
    n1 = int(input("Sartu lehen zenbakia: "))
    n2 = int(input("Sartu bigarren zenbakia: "))
    print(f"{n1} eta {n2} zenbakien ZKH: {zkh(n1, n2)}")
