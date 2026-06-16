import {useEffect, useState} from "react";
import * as MensaApi from "../api/MensaApi.js";
import UserItem from "../components/UserItem.jsx";

export default function UsersPage() {
    const [users, setUsers] = useState([])

    useEffect(() => {
        MensaApi.getUsers().then(result => {
            setUsers(result);
        });
    });

    async function deleteUser(name) {
        await MensaApi.deleteUser(name);
        setUsers(users.filter(u => u.name !== name));
    }

    return <table className="table table-striped table-borderless">
        <thead><tr>
            <th>User</th>
            <th className="d-none d-sm-table-cell">Roles</th>
            <th>Actions</th>
        </tr></thead>
        <tbody>{users.map(u =>
            <UserItem key={u.name} user={u} deleteUser={deleteUser}/>
        )}</tbody>
    </table>;
}