public class Berechne
{
    public int berechne(int x, int y)
    {
    int z;
    z=x*x+y*y-x;
    return z;
    }
    public int berechne2( int a, int b, int c)
    {
        int e;
        e= berechne(a,2)+ berechne(b,3)+ berechne(c,a);
        return e;
    }
}