import { useCallback, useState } from 'react';
import { useDropzone } from 'react-dropzone';
import axios from 'axios';

const UploadDoc = () => {

    const [file, setFile] = useState(null);
    const [fileUrl, setFileUrl] = useState('')

    const onDrop = useCallback((acceptedFiles) => {
        const uploadedFile = acceptedFiles[0];
        setFile(uploadedFile);
        setFileUrl(URL.createObjectURL(uploadedFile))
    }, [])

    const { getRootProps, getInputProps } = useDropzone({
        onDrop,
        accept: {
        'application/pdf': ['.pdf'],
        'application/msword': ['.doc']
        },
        multiple: false,
    })

    const handleUpload = async ()=>{
        if(!file) return alert('Select a file first!');
        const formData = new FormData();
        formData.append('file', file);

        await axios.post('http://localhost:8080/file/upload', formData, {
            headers:{
                'Content-Type':'multipart/form-data'
            }
        })
        alert('file uploaded successfully!')
    }


    return (
    <div className="relative h-full w-[54%] p-4">
      <div className="bg-[rgba(35,53,85,0.5)] backdrop-blur-md border border-white/10 rounded-2xl h-full w-full p-6 text-white flex flex-col justify-center items-center">
        
        {/* Dropzone */}
        <div
          {...getRootProps({
            className:
              'border-2 border-dashed border-white/30 p-10 rounded-2xl text-center cursor-pointer transition hover:border-blue-400 w-full max-w-xl',
          })}
        >
          <input {...getInputProps()} />
          <p className="text-lg font-medium text-white/80">
            Drag & drop a PDF/DOC file, or click to select one <br/>
            <span className='text-xs'>max size: 5 MB</span>
          </p>
        </div>

        {/* File details */}
        {file && (
          <div className="mt-6 w-full max-w-xl">
            <p className="text-white/90">
              <strong>Selected File:</strong> {file.name}
            </p>

            <button
              onClick={handleUpload}
              className="bg-blue-600 hover:bg-blue-700 text-white px-4 py-2 rounded-lg mt-3"
            >
              Upload
            </button>

            {/* Preview */}
            {file.type === 'application/pdf' ? (
              <iframe
                src={fileUrl}
                title="preview"
                className="mt-4 w-full h-[410px] border border-white/10 rounded-lg"
              />
            ) : (
              <p className="mt-4 text-white/60">
                DOC/DOCX preview not supported — upload to process content.
              </p>
            )}
          </div>
        )}
      </div>
    </div>
  );

}

export default UploadDoc
