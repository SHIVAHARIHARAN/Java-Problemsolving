function filtnum(arr)
{
    let nums=[]
    for(i=0;i<=arr.length;i++){
        if(typeof arr[i]=="number")
            nums.push(arr[i])
    }
    console.log(nums)
}
filtnum([1,2,"shiva",null,undefined,3,4,5,"rithi"])