let list=()=>{
    let voternamelists=[
        { name :"shiva" ,age:21},
        { name:"rithi", age:19},
        {name:"sai",age:17}
    ]
    let eligibility=voternamelists.filter(users=>users.age>=18)
    console.log(eligibility)
}
list()

