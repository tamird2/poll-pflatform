import 'bootstrap/dist/css/bootstrap.min.css';
import 'bootstrap/dist/js/bootstrap.bundle.min.js';
import './style/style.css'
import PollNav  from "./components/PollNav.jsx";
import PollRoutes  from "./routes/PollProjectRoutes.jsx";
import ErrorToastContainer from "./components/ErrorToastContainer.jsx";

export default function PollProjectFrontend() {
    return <body className="bg-primary bg-opacity-10">
    <div className="bg-primary">
        <header className="container">
            <PollNav/>
        </header>
    </div>
    <div className="bg-white">
        <main className="container pt-3 pb-4 bg-white">
            <PollRoutes/>
            <ErrorToastContainer/>
        </main>
    </div>
    <div className="border-top">
        <footer className="container pt-2">
            <p className="text-muted small">Web Technology Project (ICS), OTH Regensburg, Tamir Dvir
                Project repository: <a className="text-muted" href="https://gitlab.oth-regensburg.de/dvt35609/ics-wtp-tamir_poll_project">OTH GitLab</a></p>
        </footer>
    </div>
    </body>;
}