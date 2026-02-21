function reverse(arr){
    
    let rev=[]
    for(i=arr.length-1;i>=0;i--){
        rev.push(arr[i])
    }
    console.log(rev)
}
reverse([1,3,4])