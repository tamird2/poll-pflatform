import {useAuthContext} from "../context/AuthContextProvider.jsx";

export default function UserItem({user, deleteUser}) {
    const { auth } = useAuthContext();

    return <tr>
        <td>{user.name}</td>
        <td className="d-none d-sm-table-cell">{user.roles.join(", ")}</td>
        <td><div className="d-grid">
            <button className="btn btn-danger" disabled={user.name === auth.name}
                    onClick={() => deleteUser(user.name)}>Delete</button>
        </div></td>
    </tr>
}