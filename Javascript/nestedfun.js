function eligibility(user){
    function criteria(age){
        if(age>=18){
            console.log(`${user} is ELigible`)
        }
        else{
            console.log(`${user} is Not ELigible`)

        }
    }
    criteria(2)
}
eligibility("Shiva")