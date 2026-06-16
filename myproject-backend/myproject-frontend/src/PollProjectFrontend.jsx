import 'bootstrap/dist/css/bootstrap.min.css';
import 'bootstrap/dist/js/bootstrap.bundle.min.js';
import './style/style.css'
//import MensaNav from "./components/MensaNav.jsx";
//import MensaRoutes from "./routes/MensaRoutes.jsx";
import ErrorToastContainer from "./components/ErrorToastContainer.jsx";

export default function PollProjectFrontend() {
    return <body className="bg-primary bg-opacity-10">
    <div className="bg-primary">
        <header className="container">
            <MensaNav/>
        </header>
    </div>
    <div className="bg-white">
        <main className="container pt-3 pb-4 bg-white">
            <MensaRoutes/>
            <ErrorToastContainer/>
        </main>
    </div>
    <div className="border-top">
        <footer className="container pt-2">
            <p className="text-muted small">Summer 2026, Web Technology Project (ICS), OTH Regensburg<br/>
                Created with Spring Boot, React, Bootstrap, MariaDB, and Docker.<br/>
                Project repository: <a className="text-muted" href="https://gitlab.oth-regensburg.de/scf38786/ics-wtp-mensa">OTH GitLab</a></p>
        </footer>
    </div>
    </body>;
import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import {BrowserRouter} from "react-router";
import SchoolIdContextProvider from "./context/SchoolIdContextProvider.jsx";
import AuthContextProvider from "./context/AuthContextProvider.jsx";
import ErrorContextProvider from "./context/ErrorContextProvider.jsx";
import MensaFrontend from './PollProjectFrontend.jsx'

createRoot(document).render(
    <StrictMode>
        <AuthContextProvider>
            <SchoolIdContextProvider>
                <ErrorContextProvider>
                    <BrowserRouter>
                        <MensaFrontend/>
                    </BrowserRouter>
                </ErrorContextProvider>
            </SchoolIdContextProvider>
        </AuthContextProvider>
    </StrictMode>);}
