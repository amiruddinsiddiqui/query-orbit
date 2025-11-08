import { useNavigate } from 'react-router-dom'
import { useEffect, useState } from "react";
import axios from "axios";

const LandingPage = (props) => {

    const navigate = useNavigate();
    const[docCount, setDocCount] = useState(null);

    useEffect(() => {
    const getData = async () => {
      try {
        const res = await axios.get("http://localhost:8080/file/totalfileproccesed");
        setDocCount(res.data);
      } catch (err) {
        console.error("Error fetching total file processed:", err);
      }
    };

      getData();
    }, []);
    
    return (
    <div className="relative min-h-screen w-full bg-[linear-gradient(to_bottom,_#dfe6e8_0%,_#bcd0d4_40%,_#86afb5_70%,_#0c5c66_100%)]">

      <div className="absolute bottom-10 left-0 w-full flex flex-col items-center justify-center space-y-4 px-4 text-center">
        <h2 className="text-gray-200 font-bold text-8xl">
          Query-Orbit
        </h2>
        <h2 className="text-gray-300 font-semibold text-5xl">
          RAG-powered Bot
        </h2>

        <div >
          <h2 className='text-2xl font-semibold text-cyan-800'>
            Total files processed: {docCount !== null ? docCount : "Loading..."}
          </h2>
        </div>

        <h4 className="text-gray-700 pb-5 text-xl max-w-2xl">
          Upload documents, ask questions and get
          relevant answers — making Q&A and knowledge retrieval effortless.
          Or just search something in doc
        </h4>

        <button
          onClick={() => navigate("/actual")}
          className="bg-gray-300 text-black text-xl font-semibold px-10 py-4 rounded-3xl hover:bg-gray-400 transition active:scale-97 active:bg-slate-300"
        >
          Get Started
        </button>
      </div>
    </div>
  );
}

export default LandingPage

