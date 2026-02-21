let filtering=(arr)=>{
    newarr=[]
    for(i=0;i<arr.length;i++)
{
    if(arr[i]%2==0){
        newarr.push(arr[i])
    }
}
console.log(newarr)
}
filtering([1,2,3,5,7,8,9,10,34,56])