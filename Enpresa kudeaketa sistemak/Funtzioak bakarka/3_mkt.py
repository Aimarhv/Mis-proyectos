def zkh(a, b):
    """Zatitzaile komunik handiena (MKT kalkulatzeko behar da)."""
    a, b = abs(a), abs(b)
    while b != 0:
        a, b = b, a % b
    return a


def mkt(a, b):
    """Bi zenbakiren multiplo komunik txikiena: |a*b| / ZKH(a, b)."""
    if a == 0 or b == 0:
        return 0
    return abs(a * b) // zkh(a, b)


if __name__ == "__main__":
    n1 = int(input("Sartu lehen zenbakia: "))
    n2 = int(input("Sartu bigarren zenbakia: "))
    print(f"{n1} eta {n2} zenbakien MKT: {mkt(n1, n2)}")
