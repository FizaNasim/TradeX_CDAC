import {useEffect,useState} from "react";
import api from "../api/api";

function ManageUsers(){

const [users,setUsers]=useState([]);

useEffect(()=>{

loadUsers();

},[]);

const loadUsers=async()=>{

try{

const res=await api.get("/users");

setUsers(res.data);

}
catch(err){

console.log(err);

}

};

const deleteUser=async(id)=>{

if(!window.confirm("Delete User?")) return;

await api.delete("/users/"+id);

loadUsers();

};

return(

<div className="container py-5">

<h2 className="text-white mb-4">

Manage Users

</h2>

<table className="table table-dark">

<thead>

<tr>

<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Role</th>
<th>Action</th>

</tr>

</thead>

<tbody>

{

users.map(user=>(

<tr key={user.id}>

<td>{user.id}</td>

<td>{user.name}</td>

<td>{user.email}</td>

<td>{user.role}</td>

<td>

<button
className="btn btn-danger btn-sm"
onClick={()=>deleteUser(user.id)}
>

Delete

</button>

</td>

</tr>

))

}

</tbody>

</table>

</div>

);

}

export default ManageUsers;