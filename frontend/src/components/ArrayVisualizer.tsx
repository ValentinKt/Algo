import React from 'react';
import { motion, AnimatePresence } from 'framer-motion';

interface ArrayVisualizerProps {
  array: number[];
  comparingIndices?: number[];
  swappedIndices?: number[];
  currentIndex?: number;
  left?: number;
  right?: number;
  middle?: number;
}

const ArrayVisualizer: React.FC<ArrayVisualizerProps> = ({
  array,
  comparingIndices = [],
  swappedIndices = [],
  currentIndex,
  left,
  right,
  middle,
}) => {
  const maxValue = Math.max(...array, 1);

  return (
    <div className="flex items-end justify-center gap-1.5 h-72 p-8 bg-[#0B0F1A] rounded-2xl overflow-hidden border border-slate-800/50 shadow-[0_20px_50px_rgba(0,0,0,0.5)] relative">
      {/* Background Grid Effect */}
      <div className="absolute inset-0 opacity-[0.03] pointer-events-none" 
           style={{ backgroundImage: 'linear-gradient(#334155 1px, transparent 1px), linear-gradient(90deg, #334155 1px, transparent 1px)', backgroundSize: '24px 24px' }} />
      
      {/* Dynamic Background Glow */}
      <div className="absolute inset-0 bg-gradient-to-t from-blue-500/5 to-transparent pointer-events-none" />
      
      <AnimatePresence mode="popLayout">
        {array.map((value, index) => {
          const isComparing = comparingIndices.includes(index);
          const isSwapped = swappedIndices.includes(index);
          const isCurrent = currentIndex === index;
          const isInRange = (left !== undefined && right !== undefined) ? (index >= left && index <= right) : true;
          const isMiddle = middle === index;

          let colorClass = 'bg-blue-500/60 shadow-[0_0_15px_rgba(59,130,246,0.3)]';
          if (isComparing) colorClass = 'bg-amber-400 shadow-[0_0_25px_rgba(251,191,36,0.6)] z-10';
          if (isSwapped) colorClass = 'bg-rose-500 shadow-[0_0_25px_rgba(244,63,94,0.6)] z-10';
          if (isCurrent) colorClass = 'bg-emerald-400 shadow-[0_0_25px_rgba(52,211,153,0.6)] z-10';
          if (isMiddle) colorClass = 'bg-indigo-500 shadow-[0_0_25px_rgba(99,102,241,0.6)] z-10';
          if (!isInRange) colorClass = 'bg-slate-800 opacity-10 shadow-none';

          return (
            <motion.div
              key={`${index}-${value}`}
              layout
              initial={{ opacity: 0, scaleY: 0, y: 20 }}
              animate={{ 
                opacity: 1, 
                scaleY: 1,
                y: 0,
                transition: { 
                  type: "spring",
                  stiffness: 300,
                  damping: 30,
                  delay: index * 0.01 
                }
              }}
              exit={{ opacity: 0, scale: 0, y: -20 }}
              className={`flex-1 min-w-[8px] max-w-[40px] ${colorClass} rounded-t-lg relative group transition-all duration-300 ease-out cursor-default`}
              style={{ 
                height: `${(value / maxValue) * 100}%`,
                transformOrigin: 'bottom'
              }}
            >
              {/* Value Label (only for larger bars) */}
              {array.length < 25 && (
                <div className="absolute -top-7 left-1/2 -translate-x-1/2 text-[10px] font-black font-mono text-slate-400 opacity-0 group-hover:opacity-100 transition-opacity">
                  {value}
                </div>
              )}

              {/* Bar Top Highlight */}
              <div className="absolute top-0 left-0 right-0 h-1 bg-white/20 rounded-t-lg" />

              {/* Tooltip */}
              <div className="absolute -top-12 left-1/2 -translate-x-1/2 opacity-0 group-hover:opacity-100 transition-all duration-200 bg-slate-900/90 text-white text-[11px] font-bold px-3 py-1.5 rounded-lg border border-slate-700 backdrop-blur-md shadow-2xl pointer-events-none whitespace-nowrap z-30 scale-90 group-hover:scale-100">
                <span className="text-slate-400 mr-2">Val:</span>{value}
                <div className="text-[9px] text-slate-500 mt-0.5">Index: {index}</div>
              </div>

              {/* Special Indicators */}
              {(isMiddle || isCurrent) && (
                <motion.div 
                  initial={{ opacity: 0, y: 10 }}
                  animate={{ opacity: 1, y: 0 }}
                  className="absolute -bottom-8 left-1/2 -translate-x-1/2 flex flex-col items-center gap-1"
                >
                  <div className={`w-1.5 h-1.5 rounded-full ${isMiddle ? 'bg-indigo-500' : 'bg-emerald-500'} animate-pulse`} />
                  <span className="text-[9px] font-black tracking-widest text-slate-500 uppercase">
                    {isMiddle ? 'MID' : 'CUR'}
                  </span>
                </motion.div>
              )}
            </motion.div>
          );
        })}
      </AnimatePresence>
    </div>
  );
};

export default ArrayVisualizer;
