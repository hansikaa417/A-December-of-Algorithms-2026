def solution(n,m,o,f):
  l=[]
  for i in o:
    if i in f:
      l.append(i)
  return l
  pass

def main():
  n,m=map(int,input().split())
  o=list(map(int,input().split()))
  f=list(map(int,input().split()))
  a=solution(n,m,o,f)
  print(*a)

if __name__== "__main__":
  main()